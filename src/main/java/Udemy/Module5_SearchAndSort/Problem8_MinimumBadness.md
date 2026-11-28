# Minimum Badness

**Difficulty:** Medium

## Problem Statement

Given a map containing the names of `N` teams and their preferred positions in a competition, determine the minimum possible total badness when assigning positions to all teams.

Each team has a preferred position, represented by a positive integer. Every team must be assigned a unique actual position from `1` to `N`.

The **badness** of an individual team is defined as the absolute difference between its actual position and its preferred position:

\[
\text{Badness} = |\text{Actual Position} - \text{Preferred Position}|
\]

The **total badness** is the sum of the badness of all teams.

Your task is to arrange the teams in such a way that the total badness is minimized and return that minimum value.

When multiple teams have the same preferred position, they can be assigned consecutive actual positions in any order.

For the bucket-based approach, assume that every preferred position lies between `1` and `N`, inclusive.

## Expected Time Complexity

- **Time:** O(N), where N is the number of teams. Since preferred positions are bounded between `1` and `N`, bucket sorting can group teams by their preferred positions in linear time. Traversing the buckets and calculating the total badness also takes O(N) time.
- **Space:** O(N), for the bucket array, the lists stored inside the buckets, and the auxiliary result array.

## Function Signature(s)

```java
public static int minimumBadness(Map<String, Integer> preferredPositions)
```

## Parameters

- `preferredPositions`: A map where:
    - The key (`String`) represents a team's name.
    - The value (`Integer`) represents that team's preferred position in the competition.

## Return Value

Returns an integer representing the minimum possible total badness across all teams after assigning them unique positions from `1` to `N`.

The original input map is not modified.

## Examples

### Example 1

**Input**
```text
preferredPositions = {
    "TeamA": 1,
    "TeamB": 2,
    "TeamC": 2,
    "TeamD": 1,
    "TeamE": 5,
    "TeamF": 7,
    "TeamG": 7
}
```

**Output**
```text
5
```

**Explanation:**

There are 7 teams, so their actual positions must range from `1` to `7`.

First, arrange the teams in ascending order of their preferred positions:

| Team | Preferred Position | Actual Position | Badness |
|---|---:|---:|---:|
| TeamA | 1 | 1 | 0 |
| TeamD | 1 | 2 | 1 |
| TeamB | 2 | 3 | 1 |
| TeamC | 2 | 4 | 2 |
| TeamE | 5 | 5 | 0 |
| TeamF | 7 | 6 | 1 |
| TeamG | 7 | 7 | 0 |

The total badness is:

\[
0 + 1 + 1 + 2 + 0 + 1 + 0 = 5
\]

Therefore, the minimum possible total badness is `5`.

### Example 2

**Input**
```text
preferredPositions = {
    "TeamA": 2,
    "TeamB": 2,
    "TeamC": 2
}
```

**Output**
```text
2
```

**Explanation:**

There are 3 teams, so their actual positions must be `1`, `2`, and `3`.

All teams have the same preferred position, which is `2`.

One possible assignment is:

| Team | Preferred Position | Actual Position | Badness |
|---|---:|---:|---:|
| TeamA | 2 | 1 | 1 |
| TeamB | 2 | 2 | 0 |
| TeamC | 2 | 3 | 1 |

The total badness is:

\[
1 + 0 + 1 = 2
\]

Therefore, return `2`.

### Example 3

**Input**
```text
preferredPositions = {
    "TeamA": 1,
    "TeamB": 2,
    "TeamC": 3,
    "TeamD": 4
}
```

**Output**
```text
0
```

**Explanation:**

Each team's preferred position is already unique and matches the available actual positions.

| Team | Preferred Position | Actual Position | Badness |
|---|---:|---:|---:|
| TeamA | 1 | 1 | 0 |
| TeamB | 2 | 2 | 0 |
| TeamC | 3 | 3 | 0 |
| TeamD | 4 | 4 | 0 |

The total badness is:

\[
0 + 0 + 0 + 0 = 0
\]

Therefore, return `0`, since no assignment can produce a negative badness.

## Constraints

- `1 <= N <= 65,536`, where `N` is the number of teams.
- The input map contains exactly `N` distinct team names.
- `1 <= preferredPositions.get(team) <= N` for every team.
- Every team must receive exactly one actual position.
- Actual positions must be unique and range from `1` to `N`.
- Multiple teams may have the same preferred position.
- Team names are non-null strings.
- Preferred positions are non-null integers.
- The maximum possible total badness must fit within the Java `int` range.
- The input map is guaranteed to be non-null.