### My Daily Hub
a mobile app that uses BottomNavigation and BottomNavigationItem to switch between three functional screens: Notes, Tasks, and Calendar.

Requirements:
- Three screens: Notes (text entries), Tasks (checkbox list), Calendar (static placeholder)
- Bottom navigation bar implemented with BottomNavigation and dynamic highlighting using currentBackStackEntryAsState()
- Use sealed route objects and manage screen transitions with popUpTo, launchSingleTop, and restoreState = true
- Each screen must maintain its state properly across recompositions (via ViewModel or hoisting)
- Show how navigation impacts the backstack behavior (test and document back button behavior)
- Add icons to BottomNavigationItem using Icons.Default.*; Animate screen transitions using navigation arguments

Documentation:

The main misunderstanding for me in this task was related to state reactivity. Initially, for the checkbox in Task screen, I used `completed` field as a regular Boolean, which is in fact a static value that will only update after the change to navigating away and back, which is not expected for to-do-list users. The AI fix was to wrap it in `mutableStateOf(Boolean)` as what we did before, where the Compose can observe recompose immediately when the box was toggled.
