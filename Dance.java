class Dance {

    int danceId;
    String danceName;
    String originCountry;
    String style;
    String costume;
    String musicType;
    int performers;
    double duration;

    Form form;

    Dance(int danceId, String danceName, String originCountry,
          String style, String costume, String musicType,
          int performers, double duration, Form form) {

        this.danceId = danceId;
        this.danceName = danceName;
        this.originCountry = originCountry;
        this.style = style;
        this.costume = costume;
        this.musicType = musicType;
        this.performers = performers;
        this.duration = duration;
        this.form = form;
    }

    public void getFormDetails() {

        System.out.println("Dance Id: " + danceId);
        System.out.println("Dance Name: " + danceName);
        System.out.println("Origin Country: " + originCountry);
        System.out.println("Style: " + style);
        System.out.println("Costume: " + costume);
        System.out.println("Music Type: " + musicType);
        System.out.println("Performers: " + performers);
        System.out.println("Duration: " + duration);

        form.getFormDetails();

        System.out.println("-------------------------------------");
    }
}