class Solution(object):
    def smallestStringWithSwaps(self, s, pairs):
        parent = list(range(len(s)))
        def find(x):
            if parent[x] != x:
                parent[x] = find(parent[x])
            return parent[x]
        def union(a, b):
            pa = find(a)
            pb = find(b)
            if pa != pb:
                parent[pa] = pb
        for a, b in pairs:
            union(a, b)
        groups = {}
        for i in range(len(s)):
            root = find(i)
            if root not in groups:
                groups[root] = []
            groups[root].append(i)
        result = list(s)
        for indices in groups.values():
            chars = sorted(s[i] for i in indices)
            for i, ch in zip(sorted(indices), chars):
                result[i] = ch
        return "".join(result)