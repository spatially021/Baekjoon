use std::io::{stdin, Read};

fn main() {
    let mut input = String::new();
    stdin().read_to_string(&mut input).unwrap();
    let mut input = input.split_ascii_whitespace().flat_map(str::parse::<usize>);

    let t = input.next().unwrap();

    for _ in 0..t {
        let n = input.next().unwrap();
        let mut arr: Vec<usize> = Vec::new();

        for _ in 0..n {
            arr.push(input.next().unwrap());
        }

        let mut sum = 0;
        let mut max = 0;

        for i in (0..n).rev() {
            if arr[i] < max {
                sum += max - arr[i];
            } else {
                max = arr[i];
            }
        }

        println!("{sum}");
    }
}
