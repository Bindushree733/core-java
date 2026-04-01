class ECommerce {

    public String productNames[] = new String[26];
    int index;

    public boolean addProduct(String product){
        boolean isProductAdded = false;

        if(index < productNames.length){
            if(product != null){
                productNames[index++] = product;
                isProductAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isProductAdded;
    }

    public void getProducts(){
        for(String p : productNames){
            System.out.println(p);
        }
    }

    public String getProductByIndex(int index){
        String p = null;

        if(index < productNames.length){
            p = productNames[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return p;
    }

    public int getIndexByProduct(String product){
        int i = 0;

        for(String p : productNames){
            System.out.println(p);
            if(product == p){
                return i;
            }
            i++;
        }

        return i;
    }

    
    public boolean updateProduct(String existingProduct, String updatedProduct){
        boolean isUpdated = false;

        if(updatedProduct != null){
            for(int i = 0; i < productNames.length; i++){
                if(productNames[i] == existingProduct){
                    productNames[i] = updatedProduct;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("product not found " + existingProduct);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }


    public boolean deleteProduct(String product){
        boolean isDeleted = false;

        if(product != null){
            for(int i = 0; i < productNames.length; i++){

                if(productNames[i] == product){

                    for(int j = i; j < productNames.length - 1; j++){
                        productNames[j] = productNames[j + 1];
                    }

                    productNames[productNames.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("product not found " + product);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	


    public boolean createProductNames(String productNames[], int size) {
        boolean isProductNamesCreated = false;

        if (size == this.productNames.length) {
            this.productNames = productNames;
            isProductNamesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isProductNamesCreated;
    }

    public void getProductNames() {
        for (String name : productNames) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}