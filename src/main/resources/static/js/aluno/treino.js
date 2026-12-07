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

    $('#btnNovaFicha').click(function () {
        alert('Criar nova ficha!');
    });

});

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
