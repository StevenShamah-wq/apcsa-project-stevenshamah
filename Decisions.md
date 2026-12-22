
# Decisions — Movie Ratings App

Steven Shamah, Steven Chehabar, Jonathan Perkelvald

## Decision 1
- **Type:** if-else
- **Rule:** If the movie is rated 7 or higher, it says worth watching. If not, it says not worth watching.
- **Where it fits:** On the movie page next to the rating.

| Input | Expected | Actual |
|---|---|---|
| averageRating = 9.0 | Worth watching | Worth watching |
| averageRating = 6.0 | Not worth watching | Not worth watching |

## Decision 2
- **Type:** if
- **Rule:** If someone searches without typing a movie name, it tells them to enter one.
- **Where it fits:** The search bar.

| Input | Expected | Actual |
|---|---|---|
| movieTitle = "" | Please enter a movie title | Please enter a movie title |
| movieTitle = "Batman" | Nothing | Nothing |

## Decision 3
- **Type:** else-if
- **Rule:** If the rating is 8.5 or higher, it says excellent. If it's 7 or higher, it says good. If it's 5 or higher, it says average. Anything lower is poor.
- **Where it fits:** On the movie page.

| Input | Expected | Actual |
|---|---|---|
| averageRating = 9.2 | Excellent | Excellent |
| averageRating = 7.5 | Good | Good |
| averageRating = 6.0 | Average | Average |
| averageRating = 3.0 | Poor | Poor |

## Decision 4
- **Type:** else-if
- **Rule:** If a movie has 100 or more reviews, it says very popular. If it has 25 or more, it says popular. Otherwise, it says not enough reviews.
- **Where it fits:** Next to the number of reviews.

| Input | Expected | Actual |
|---|---|---|
| numberOfReviews = 150 | Very popular | Very popular |
| numberOfReviews = 50 | Popular | Popular |
| numberOfReviews = 10 | Not enough reviews yet | Not enough reviews yet |

## Decision 5
- **Type:** else-if
- **Rule:** If the user chooses Short, it shows a short summary. If they choose Detailed, it shows a detailed one. Anything else shows the default.
- **Where it fits:** The movie summary section.

| Input | Expected | Actual |
|---|---|---|
| summaryChoice = "Short" | Show short summary | Show short summary |
| summaryChoice = "Detailed" | Show detailed summary | Show detailed summary |
| summaryChoice = "Other" | Show default summary | Show default summary |

## Decision 6
- **Type:** Nested if
- **Rule:** If the movie is rated 7 or higher, it checks how many reviews it has. If it has 10 or more, it is recommended and well rated. If it has fewer, it needs more reviews. If the rating is below 7, it is not recommended.
- **Where it fits:** The recommendation on the movie page.

| Input | Expected | Actual |
|---|---|---|
| rating = 8.0, reviews = 50 | Recommended and well rated | Recommended and well rated |
| rating = 8.0, reviews = 5 | Recommended but needs more reviews | Recommended but needs more reviews |
| rating = 5.0, reviews = 50 | Not recommended | Not recommended |

## Decision 7
- **Type:** && 
- **Rule:** If a movie has at least one rating and its average is 7 or higher, it can be recommended. It checks that there is at least one rating first so it doesn't divide by zero.
- **Where it fits:** When the app decides if a movie can be recommended.

| Input | Expected | Actual |
|---|---|---|
| ratings = 10, total = 80.0 | Movie can be recommended | Movie can be recommended |
| ratings = 10, total = 50.0 | Movie cannot be recommended | Movie cannot be recommended |
| ratings = 0, total = 0.0 | Movie cannot be recommended | Movie cannot be recommended |

## Decision 8
- **Type:** ||
- **Rule:** If a spoiler-free summary or a detailed summary is available, it shows a summary. If neither is available, it says no summary is available.
- **Where it fits:** The movie summary section.

| Input | Expected | Actual |
|---|---|---|
| spoiler-free = true, detailed = false | Display summary | Display summary |
| spoiler-free = false, detailed = true | Display summary | Display summary |
| spoiler-free = false, detailed = false | No summary available | No summary available |

## Decision 9
- **Type:** De Morgan's Law
- **Rule:** The app checks if a movie has a rating of at least 7 and at least 10 ratings. Both ways of writing the code should give the same answer.
- **Where it fits:** When the app decides if a movie should be recommended.

| Input | Expected | Actual |
|---|---|---|
| rating = 8.0, ratings = 20 | Both true | Both true |
| rating = 6.0, ratings = 20 | Both false | Both false |
| rating = 8.0, ratings = 5 | Both false | Both false |

## Decision 10
- **Type:** My choice (else-if)
- **Rule:** If the user chooses Action, it shows action recommendations. If they choose Comedy, it shows comedy recommendations. Anything else shows other recommendations.
- **Where it fits:** The recommendations page.

| Input | Expected | Actual |
|---|---|---|
| genre = "Action" | Action recommendations | Action recommendations |
| genre = "Comedy" | Comedy recommendations | Comedy recommendations |
| genre = "Drama" | Other recommendations | Other recommendations |

## AI Log
- **Did I use AI?** Yes
- **Tool:** ChatGPT
- **What I asked:** I asked ChatGPT to help me make 10 decisions for my movie app.
- **What it gave me:** It helped me with the Java code and ideas for decisions.
- **What I changed:** I wrote the explanations above the code myself so I could understand them.
- **A line I can explain:**
  if (averageRating >= 7.0)
  This checks if the movie has a rating of 7 or higher. If it does, it says worth watching.
