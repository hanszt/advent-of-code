mod day01;

fn main() {
    println!("\nDay 1 Dusty Shed");
    let input = include_str!("../../input/day01.txt");
    println!("part 1: {}", day01::part_1(input));
    println!("part 2: {}", day01::part_2(input));
}
