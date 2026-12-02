# Soccer Manager

**Java · Android · ViewPager2 · Self-practice**

An Android browser for teams, players, and matches. Each category has its own tab and sortable list, and a shared search field filters the active tab. The app uses sample data to practice separating the Android UI from the models and repositories.

| Explore | Source |
| --- | --- |
| Tab navigation, search, and sort controls | [MainActivity.java](main/java/com/example/soccermanager/MainActivity.java) |
| Fragments and pager adapter | [UI package](main/java/com/example/soccermanager/ui/) |
| Generic repository and soccer-specific data access | [Repository package](main/java/com/example/soccermanager/repository/) |
| Team traversal | [TeamIterator.java](main/java/com/example/soccermanager/iterator/TeamIterator.java) |

## Run in Android Studio

Create a Java **Empty Views Activity** project with the package `com.example.soccermanager`. Copy the contents of [main](main/) into the app module’s `src/main`. Add the AndroidX and Material libraries used by the source, including RecyclerView, ViewPager2, and ConstraintLayout, then run on an emulator or device.
