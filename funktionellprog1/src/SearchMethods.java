import java.util.*;
import java.util.stream.Collectors;

public class SearchMethods {


    public long howManyMovies(List<Movie> movieList) {
        return movieList.stream()
                .filter(m -> m.getYear() == 1975)
                .count();
    }


    public int lengthOfLongestMovie(List<Movie> movieList) {
        return movieList.stream()
                .mapToInt(Movie::getRuntime)
                .max()
                .orElse(0);
    }


    public long howManyUniqueGenres(List<Movie> movieList) {
        return movieList.stream()
                .flatMap(m -> m.getGenres().stream())
                .distinct()
                .count();
    }


    public List<String> actorsInHighestRatedMovie(List<Movie> movieList) {
        return movieList.stream()
                .max(Comparator.comparing(Movie::getImdbRating))
                .map(Movie::getCast)
                .orElse(List.of());
    }


    public String movieWithTheFewestActorsListed(List<Movie> movieList) {
        return movieList.stream()
                .min(Comparator.comparing(m -> m.getCast().size()))
                .map(Movie::getTitle)
                .orElse("");
    }


    public long allUniqueLanguages(List<Movie> movieList) {
        return movieList.stream()
                .flatMap(m -> m.getLanguages().stream())
                .distinct()
                .count();
    }


    public boolean anyDoubletteTitles(List<Movie> movieList) {
        return movieList.stream()
                .collect(Collectors.groupingBy(Movie::getTitle, Collectors.counting()))
                .values()
                .stream()
                .anyMatch(c -> c > 1);
    }


    public long amountOfActorsInMoreThanOneMovie(List<Movie> movieList) {

        Map<String, Long> actorCount =
                movieList.stream()
                        .flatMap(m -> m.getCast().stream())
                        .collect(Collectors.groupingBy(a -> a, Collectors.counting()));

        return actorCount.values()
                .stream()
                .filter(c -> c > 1)
                .count();
    }


    public String actorInTheMostMovies(List<Movie> movieList) {

        return movieList.stream()
                .flatMap(m -> m.getCast().stream())
                .collect(Collectors.groupingBy(a -> a, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");
    }
}