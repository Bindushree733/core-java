class ECommerce {
    String productNames[] = new String[26];
    int index;

    public boolean addProduct(String product){
        boolean isAdded = false;

        if(product != null && !product.isEmpty()){
            if(index < productNames.length){
                productNames[index] = product;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid product name");
        }

        return isAdded;
    }

    public void getProducts(){
        for(String p : productNames){
            System.out.println(p);
        }
    }
}