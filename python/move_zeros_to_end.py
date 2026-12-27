def move_zeroes(nums):
    """Move all zeros to the end in place, keeping the order of non-zero values."""
    write = 0  # where the next non-zero value goes
    for read in range(len(nums)):
        if nums[read] != 0:
            nums[write], nums[read] = nums[read], nums[write]
            write += 1
    return nums


if __name__ == "__main__":
    print(move_zeroes([0, 1, 0, 3, 12]))   # [1, 3, 12, 0, 0]
    print(move_zeroes([0]))                # [0]
    print(move_zeroes([4, 2, 0, 0, 5]))    # [4, 2, 5, 0, 0]
