function outer() {
  let x = "JavaScript";
  function inner() {
    x = 42;  // no type restriction
    return x;
  }
  return inner();
}

console.log(outer());