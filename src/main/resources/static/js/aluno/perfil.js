$(document).ready(function () {
    
    let conquistas = [
    {
        conquista: "diasEmExercicio",
        titulo: "Dias em Exercício",
        nivel: 5,
        info: "Tem mais de 200 dias de exercícios concluídos!",
        data: "2026-11-01"
    },
    {
        conquista: "quilometrosPercorridosEsteira",
        titulo: "Quilômetros Percorridos",
        nivel: 3,
        info: "Tem mais de 100 km percorridos na Esteira!",
        data: "2026-11-11"
    },
    {
        conquista: "diasPorSemana",
        titulo: "Dias por Semana",
        nivel: 4,
        info: "Você regularmente faz mais 4 ou mais dias de exercícios por semana!",
        data: "2026-04-23"
    }
]
montarConquistas(conquistas);
});
function montarConquistas(conquistas) {
    let iconConquistas = {"diasEmExercicio": "bi-calendar-check",
        "quilometrosPercorridosEsteira" :"bi-person-walking",
        "diasPorSemana": "bi-calendar",
        "quiilometrosPercorridosBicicleta": "bi-bicycle",
        "diasDeTreino": "bi-dumbbell",
        "diasDeTreinoSeguidos": "bi-check-circle",
        "diasDeTreinoSemanal": "bi-calendar-week",
        "diasDeTreinoMensal": "bi-calendar-month",
        "diasDeTreinoAnual": "bi-calendar-year"};
    let htmlConquistas = '';
    conquistas.forEach(conquista => {
        htmlConquistas += ` <span class="conquista-selo" data-bs-toggle="tooltip"  data-bs-html="true" data-bs-custom-class="dica-superficie" data-bs-placement="top" title="${conquista.titulo} (nível ${conquista.nivel}) <br> ${conquista.info} <br> Desde: ${convertData(conquista.data, 'BDpBR')}"><i class="bi ${iconConquistas[conquista.conquista]}" aria-hidden="true"></i><span class="conquista-nivel" aria-hidden="true">${conquista.nivel}</span></span>`;
    });
    

    $("#conquistas").html(htmlConquistas);

}
