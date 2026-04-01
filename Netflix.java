class Netflix {

    public String webSeries[] = new String[18];
    int index;

    public boolean addWebSeries(String series){
        boolean isWebSeriesAdded = false;

        if(index < webSeries.length){
            if(series != null){
                webSeries[index++] = series;
                isWebSeriesAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isWebSeriesAdded;
    }

    public void getWebSeries(){
        for(String ws : webSeries){
            System.out.println(ws);
        }
    }

    public String getWebSeriesByIndex(int index){
        String ws = null;

        if(index < webSeries.length){
            ws = webSeries[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return ws;
    }

    public int getIndexByWebSeries(String series){
        int i = 0;

        for(String ws : webSeries){
            System.out.println(ws);
            if(series == ws){
                return i;
            }
            i++;
        }

        return i;
    }

   
    public boolean updateWebSeries(String existingSeries, String updatedSeries){
        boolean isUpdated = false;

        if(updatedSeries != null){
            for(int i = 0; i < webSeries.length; i++){
                if(webSeries[i] == existingSeries){
                    webSeries[i] = updatedSeries;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("web series not found " + existingSeries);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

   
    public boolean deleteWebSeries(String series){
        boolean isDeleted = false;

        if(series != null){
            for(int i = 0; i < webSeries.length; i++){

                if(webSeries[i] == series){

                    for(int j = i; j < webSeries.length - 1; j++){
                        webSeries[j] = webSeries[j + 1];
                    }

                    webSeries[webSeries.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("web series not found " + series);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	
	public boolean createWebSeries(String webSeries[], int size) {
        boolean isWebSeriesCreated = false;

        if (size == this.webSeries.length) {
            this.webSeries = webSeries;
            isWebSeriesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isWebSeriesCreated;
    }

    public void getWebSeriesNames() {
        for (String name : webSeries) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}