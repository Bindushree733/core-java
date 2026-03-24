class Netflix {
    String webSeries[] = new String[18];
    int index;

    public boolean addWebSeries(String webSeries){
        boolean isAdded = false;

        if(webSeries != null && !webSeries.isEmpty()){
            if(index < this.webSeries.length){
                this.webSeries[index] = webSeries;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid web series name");
        }

        return isAdded;
    }

    public void getWebSeries(){
        for(String ws : webSeries){
            System.out.println(ws);
        }
    }
}