function moveZeroes(nums) {
  let write = 0; // where the next non-zero value goes
  for (let read = 0; read < nums.length; read++) {
    if (nums[read] !== 0) {
      [nums[write], nums[read]] = [nums[read], nums[write]];
      write++;
    }
  }
  return nums;
}

console.log(moveZeroes([0, 1, 0, 3, 12]));  // [1, 3, 12, 0, 0]
console.log(moveZeroes([0]));               // [0]
console.log(moveZeroes([4, 2, 0, 0, 5]));   // [4, 2, 5, 0, 0]

module.exports = { moveZeroes };
