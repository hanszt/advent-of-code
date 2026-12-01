use std::cmp::Ordering;
use std::collections::HashMap;

fn solve<F>(input: &str, mut comparator: F) -> usize
where
    F: FnMut(&usize, &usize) -> Ordering,
{
    let mut counts: HashMap<&str, usize> = HashMap::new();
    for line in input.lines() {
        if !line.is_empty() {
            *counts.entry(line.trim()).or_insert(0) += 1;
        }
    }

    let mut entries: Vec<(&str, usize)> = counts.into_iter().collect();

    if entries.len() > 3 {
        entries.select_nth_unstable_by(2, |(_, c1), (_, c2)| comparator(c1, c2));
    }

    entries
        .iter()
        .take(3)
        .map(|(s, _)| s.parse::<usize>().unwrap())
        .product()
}

pub fn part_1(input: &str) -> usize {
    // Ascending count (least frequent 3)
    solve(input, |a, b| b.cmp(a))
}

pub fn part_2(input: &str) -> usize {
    // Descending count (most frequent 3)
    solve(input, |a, b| a.cmp(b))
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn part_1_test() {
        assert_eq!(part_1(include_str!("../../input/day01.txt")), 82169685);
    }

    #[test]
    fn part_2_test() {
        assert_eq!(part_2(include_str!("../../input/day01.txt")), 201179790);
    }
}
