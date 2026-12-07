$(document).ready(function () {

    let fichaAtual = {
        'treinoA': {
            'Nome': 'Treino A',
            'tempoDescanso': '60',
            'exercicios': [
                { 'exercicio': 'Supino Reto', 'series': 3, 'repeticoes': 10 },
                { 'exercicio': 'Puxada na Barra', 'series': 3, 'repeticoes': 12 },
            ]
        },
         'treinoB': {
            'Nome': 'Treino B',
            'tempoDescanso': '40',
            'exercicios': [
                { 'exercicio': 'Agachamento', 'series': 4, 'repeticoes': 8 },
                { 'exercicio': 'Leg Press', 'series': 3, 'repeticoes': 10 }]
            
        },
    }
    montaTabelaTreino(fichaAtual);

    configurarMontagemFicha();

});

function configurarMontagemFicha() {
    const modal = $('#modalFicha')[0];
    const confirmacao = $('#confirmarCancelamentoFicha')[0];
    const urlCategorias = $(modal).attr('data-url-categorias');
    const listaTreinos = $('#treinosNovaFicha');
    const botaoTreino = $('#btnAdicionarTreino');
    const statusCatalogo = $('#statusCatalogoFicha');
    const letras = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ';
    let categorias = [];
    let carregandoCategorias = false;

    $('#btnNovaFicha').on('click', function () {
        modal.showModal();
        if (!categorias.length && !carregandoCategorias) {
            carregandoCategorias = true;
            botaoTreino.prop('disabled', true);
            statusCatalogo.text('Carregando categorias…').prop('hidden', false);

            $.getJSON(urlCategorias)
                .done(function (dados) {
                    categorias = dados;
                    botaoTreino.prop('disabled', !categorias.length);
                    statusCatalogo.text('Nenhuma categoria cadastrada.').prop('hidden', categorias.length > 0);
                })
                .fail(function () {
                    statusCatalogo.text('Não foi possível carregar as categorias. Cancele e abra a janela para tentar novamente.');
                })
                .always(function () {
                    carregandoCategorias = false;
                });
        }
    });

    $('#btnCancelarFicha').on('click', solicitarCancelamento);
    $(modal).on('cancel', function (evento) {
        evento.preventDefault();
        solicitarCancelamento();
    });

    $(confirmacao).on('close', function () {
        if (confirmacao.returnValue === 'descartar') {
            cancelarBuscas(listaTreinos);
            listaTreinos.empty();
            atualizarTreinos();
            modal.close();
        }
    });

    botaoTreino.on('click', function () {
        if (listaTreinos.children().length >= letras.length || !categorias.length) {
            return;
        }

        const treino = $($('#modeloTreinoFicha')[0].content.firstElementChild.cloneNode(true));
        adicionarLinha(treino.find('tbody'));
        listaTreinos.append(treino);
        atualizarTreinos();
        treino.find('.descanso-treino').trigger('focus');
    });

    listaTreinos.on('click', '.btn-remover-treino', function () {
        const treino = $(this).closest('section');
        const vizinho = treino.next().add(treino.prev()).first();
        cancelarBuscas(treino);
        treino.remove();
        atualizarTreinos();
        (vizinho.length ? vizinho.find('.descanso-treino') : botaoTreino).trigger('focus');
    });

    listaTreinos.on('click', '.btn-remover-exercicio', function () {
        const linha = $(this).closest('tr');
        const adicionar = linha.closest('section').find('.btn-adicionar-exercicio');
        const vizinho = linha.next().add(linha.prev()).first();
        cancelarBuscas(linha);
        linha.remove();
        (vizinho.length ? vizinho.find('.categoria-exercicio') : adicionar).trigger('focus');
    });

    listaTreinos.on('click', '.btn-adicionar-exercicio', function () {
        const linha = adicionarLinha($(this).closest('section').find('tbody'));
        linha.find('.categoria-exercicio').trigger('focus');
    });

    listaTreinos.on('change', '.categoria-exercicio', function () {
        const categoria = $(this);
        const categoriaId = categoria.val();
        const linha = categoria.closest('tr');
        const exercicio = linha.find('.exercicio-treino');
        const status = linha.find('.status-exercicio');

        // Cancela a busca anterior da linha se o aluno trocar de categoria.
        const buscaAnterior = categoria.data('busca-exercicios');
        if (buscaAnterior) {
            buscaAnterior.abort();
        }

        exercicio.prop('disabled', true);
        status.prop('hidden', true);
        preencherOpcoes(exercicio, categoriaId ? 'Carregando…' : 'Selecione uma categoria', []);
        if (!categoriaId) {
            return;
        }

        const busca = $.getJSON(urlCategorias + '/' + encodeURIComponent(categoriaId) + '/exercicios')
            .done(function (dados) {
                preencherOpcoes(exercicio, dados.length ? 'Selecione um exercício' : 'Nenhum exercício disponível', dados);
                exercicio.prop('disabled', !dados.length);
            })
            .fail(function (_, motivo) {
                if (motivo !== 'abort') {
                    preencherOpcoes(exercicio, 'Exercícios indisponíveis', []);
                    categoria.val('');
                    status.text('Selecione a categoria novamente para tentar carregar os exercícios.').prop('hidden', false);
                }
            })
            .always(function () {
                categoria.removeData('busca-exercicios');
            });
        categoria.data('busca-exercicios', busca);
    });

    function solicitarCancelamento() {
        if (!listaTreinos.children().length) {
            modal.close();
            return;
        }

        confirmacao.returnValue = '';
        confirmacao.showModal();
    }

    function atualizarTreinos() {
        const treinos = listaTreinos.children();
        treinos.each(function (indice) {
            const titulo = 'Treino ' + letras[indice];
            $(this).find('.titulo-treino').text(titulo);
            $(this).find('.btn-remover-treino').text('Remover ' + titulo);
        });

        const limiteAtingido = treinos.length >= letras.length;
        botaoTreino.prop('disabled', limiteAtingido || !categorias.length);
        statusCatalogo.text('A ficha já tem 26 treinos, de A a Z.').prop('hidden', !limiteAtingido);
    }

    function cancelarBuscas(container) {
        container.find('.categoria-exercicio').each(function () {
            const busca = $(this).data('busca-exercicios');
            if (busca) {
                busca.abort();
            }
        });
    }

    function adicionarLinha(tabela) {
        const linha = $($('#modeloExercicioFicha')[0].content.firstElementChild.cloneNode(true));
        preencherOpcoes(linha.find('.categoria-exercicio'), 'Selecione uma categoria', categorias);
        preencherOpcoes(linha.find('.exercicio-treino'), 'Selecione uma categoria', []);
        tabela.append(linha);
        return linha;
    }
}

function preencherOpcoes(select, mensagem, opcoes) {
    select.empty().append(new Option(mensagem, ''));
    opcoes.forEach(function (opcao) {
        select.append(new Option(opcao.nome, opcao.id));
    });
}

function montaTabelaTreino(ficha){
    let html = '<hr class="divisor">';
    Object.values(ficha).forEach(treino => {
        html += '<table class="table table-bordered table-hover ficha-tabela">';
        html += `<caption>
            <strong>${treino.Nome}</strong>
            <span>Tempo de descanso: ${treino.tempoDescanso} segundos</span>
        </caption>`;
        html += '<thead><tr><th scope="col">Exercício</th><th scope="col">Séries</th><th scope="col">Repetições</th></tr></thead><tbody>';
        treino.exercicios.forEach(exercicio => {
            html += '<tr><td>'+exercicio.exercicio+'</td><td>'+exercicio.series+'</td><td>'+exercicio.repeticoes+'</td></tr>';
        });
        html += '</tbody></table>';
    });

    $("#fichaAtual").html(html);


}
