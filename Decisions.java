public class Decisions {

    public static void main(String[] args) {

     {   // DECISION 1

        // This chain is stating that if the movie is rated 7 or above,
        // then the app will say "Worth watching." If it is below 7,
        // then it will say "Not worth watching."

        double averageRating = 9.0;

        if (averageRating >= 7.0) {
            System.out.println("Worth watching");
        } else {
            System.out.println("Not worth watching");
        }
}


      {  // DECISION 2

        // This chain is stating that if the user searches for a movie
        // without entering a title, the app will tell them to enter
        // a movie title.

        String movieTitle = "";

        if (movieTitle.equals("")) {
            System.out.println("Please enter a movie title");
        }
}


      {  // DECISION 3

        // This chain is stating that if the movie is rated 8.5 and above,
        // it will be considered excellent. If it is 7 and above, it will
        // be considered good. If it is 5 and above, it will be considered
        // average. Anything below 5 will be considered poor.

        averageRating = 9.2;

        if (averageRating >= 8.5) {
            System.out.println("Excellent");
        } else if (averageRating >= 7.0) {
            System.out.println("Good");
        } else if (averageRating >= 5.0) {
            System.out.println("Average");
        } else {
            System.out.println("Poor");
        }
}

    {    // DECISION 4

        // This chain is stating that if the movie has 100 or more
        // reviews, it will be considered very popular. If it has
        // 25 or more reviews, it will be considered popular.
        // Anything below 25 will say not enough reviews yet.

        int numberOfReviews = 150;

        if (numberOfReviews >= 100) {
            System.out.println("Very popular");
        } else if (numberOfReviews >= 25) {
            System.out.println("Popular");
        } else {
            System.out.println("Not enough reviews yet");
        }
}


      {  // DECISION 5

        // This chain is stating that if the user chooses Short,
        // the app will show a short summary. If they choose Detailed,
        // it will show a detailed summary. Anything else will show
        // the default summary.

        String summaryChoice = "Short";

        if (summaryChoice.equals("Short")) {
            System.out.println("Show short summary");
        } else if (summaryChoice.equals("Detailed")) {
            System.out.println("Show detailed summary");
        } else {
            System.out.println("Show default summary");
        }
}

       { // DECISION 6

        // This chain is stating that if the movie is rated 7 or above,
        // the app will then check how many reviews it has. If it has
        // at least 10 reviews, it will be recommended and well rated.
        // If it has less than 10 reviews, it will still be recommended
        // but needs more reviews. If its rating is below 7, it will
        // not be recommended.

        averageRating = 8.0;
        numberOfReviews = 50;

        if (averageRating >= 7.0) {
            if (numberOfReviews >= 10) {
                System.out.println("Recommended and well rated");
            } else {
                System.out.println("Recommended but needs more reviews");
            }
        } else {
            System.out.println("Not recommended");
        }
}

      {  // DECISION 7

        // This chain is stating that if the movie has at least one
        // rating and its average rating is 7 or above, it can be
        // recommended. The app checks if there is at least one rating
        // first so it does not divide by zero.

        int numberOfRatings = 10;
        double totalRating = 80.0;

        if (numberOfRatings > 0 &&
            totalRating / numberOfRatings >= 7.0) {
            System.out.println("Movie can be recommended");
        } else {
            System.out.println("Movie cannot be recommended");
        }
}

      {  // DECISION 8

        // This chain is stating that if a spoiler-free summary
        // or a detailed summary is available, the app will display
        // a summary. If neither is available, it will say that
        // no summary is available.

        boolean spoilerFreeAvailable = true;
        boolean detailedSummaryAvailable = false;

        if (spoilerFreeAvailable || detailedSummaryAvailable) {
            System.out.println("Display summary");
        } else {
            System.out.println("No summary available");
        }
}

        { // DECISION 9

        // This chain is stating that if the movie is rated at least 7
        // and has at least 10 ratings, it qualifies for recommendation.
        // The two conditions below are written in different ways using
        // De Morgan's Law, and they should give the same answer.

        averageRating = 8.0;
        numberOfRatings = 20;

        boolean firstWay =
            !(averageRating < 7.0 || numberOfRatings < 10);

        boolean secondWay =
            averageRating >= 7.0 && numberOfRatings >= 10;

        System.out.println("First way: " + firstWay);
        System.out.println("Second way: " + secondWay);
        System.out.println("Do they agree? " + (firstWay == secondWay));
} 
}

       { // DECISION 10

        // This chain is stating that if the user chooses Action,
        // the app will show action movie recommendations. If they
        // choose Comedy, it will show comedy recommendations.
        // Anything else will show other genre recommendations.

        String genre = "Action";

        if (genre.equals("Action")) {
            System.out.println("Show action movie recommendations");
        } else if (genre.equals("Comedy")) {
            System.out.println("Show comedy movie recommendations");
        } else {
            System.out.println("Show other genre recommendations");
        }

    }
}
