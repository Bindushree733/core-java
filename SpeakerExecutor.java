class SpeakerExecutor {

	public static void main(String[] args) {

        boolean ref = Speaker.onOrOff();
        System.out.println("The speaker connected is " + ref);

        

        int vol = Speaker.increaseVolume();
        System.out.println("Current volume is " + vol);

        vol = Speaker.increaseVolume();
        System.out.println("Current volume is " + vol);

        vol = Speaker.increaseVolume();
        System.out.println("Current volume is " + vol);

        vol = Speaker.increaseVolume();
        System.out.println("Current volume is " + vol);

        vol = Speaker.increaseVolume();
        System.out.println("Current volume is " + vol);

        vol = Speaker.increaseVolume();
        System.out.println("Current volume is " + vol);

        vol = Speaker.increaseVolume();
        System.out.println("Current volume is " + vol);

        vol = Speaker.increaseVolume();
        System.out.println("Current volume is " + vol);

        vol = Speaker.increaseVolume();  // Max reached here
        System.out.println("Current volume is " + vol);
    }
}
