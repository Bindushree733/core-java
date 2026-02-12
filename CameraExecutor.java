class CameraExecutor {
    public static void main(String[] args) {

        boolean ref = Camera.onOrOff();
        System.out.println("The Camera connected is: " + ref);

        int zoom;

        zoom = Camera.increaseZoom();
        System.out.println("Zoom Level: " + zoom);
        zoom = Camera.increaseZoom();
        System.out.println("Zoom Level: " + zoom);
        zoom = Camera.increaseZoom();
        System.out.println("Zoom Level: " + zoom);
        zoom = Camera.increaseZoom();
        System.out.println("Zoom Level: " + zoom);
        zoom = Camera.increaseZoom();
        System.out.println("Zoom Level: " + zoom);
        zoom = Camera.increaseZoom();
        System.out.println("Zoom Level: " + zoom);
        zoom = Camera.increaseZoom();
        System.out.println("Zoom Level: " + zoom);
        zoom = Camera.increaseZoom();
        System.out.println("Zoom Level: " + zoom);

        boolean off = Camera.onOrOff();
        System.out.println("The Camera connected is: " + off);
    }
}
