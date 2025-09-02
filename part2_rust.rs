// Rust: ownership, borrowing, and automatic frees (Drop)

fn grow_and_sum(buf: &mut Vec<i32>, extra: &[i32]) -> i32 {
    // Borrowing: &mut Vec<i32> lets us modify without taking ownership.
    buf.extend_from_slice(extra);
    buf.iter().sum()
}

fn main() {
    // Owned vector on the heap
    let mut data = vec![1, 2, 3];

    // Box allocates a single value on the heap; dropped automatically at end of scope
    let x = Box::new(40);
    println!("Boxed value = {}", x);

    // Borrow data mutably, do not move it
    let sum = grow_and_sum(&mut data, &[4, 5, 6]);
    println!("sum = {}", sum);

    // At the end of main, Rust drops `x` and `data` automatically.
    // No delete/free calls; the borrow checker guarantees no dangling references.
}