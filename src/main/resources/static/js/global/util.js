function convertData(data, formato) {
    if(formato == "BDpBR"){
        let dataArray = data.split("-");
        let dataFormatada = dataArray[2] + "/" + dataArray[1] + "/" + dataArray[0];
        return dataFormatada;
    }
    if(formato == "BRpBD"){
        let dataArray = data.split("/");
        let dataFormatada = dataArray[2] + "-" + dataArray[1] + "-" + dataArray[0];
        return dataFormatada;
    }
    
}