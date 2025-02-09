func merge(nums1 []int, m int, nums2 []int, n int) {
    // Start filling from the end of nums1
    i, j, k := m-1, n-1, m+n-1

    // Iterate while there are elements in both nums1 and nums2
    for j >= 0 {
        if i>=0 && nums1[i] > nums2[j] {
            nums1[k] = nums1[i]
            i--
        } else  {
            nums1[k] = nums2[j]
            j--
        }
        k--
    }

    // If there are remaining elements in nums2, copy them over

}