from Solution import Solution

part : int = 4

PATTERN = "roygbv"

def distance(location: str , target: str) -> int:
    # print(f"{location} -> {target}")
    start_index = PATTERN.index(location)
    target_index = PATTERN.index(target)

    dist = (target_index-start_index)%len(PATTERN)
    return dist if dist != 0 else len(PATTERN)


class TodaysSolution(Solution):
    def part_1(self, data: list[str]) -> int:
        d = data[0]
        dist = 0
        location="r"
        for c in d :
            dist += distance(location, c)
            location = c
        return dist

    def part_2(self, data: list[str]) -> int:
        tally = {}
        for c in PATTERN:
            tally[c] = 0

        for c in data[0]:
            tally[c] = tally[c] + 1

        distance = 0
        offset = 0
        location = "r"
        while sum(tally.values()) != 0:
            while tally[location] != 0:
                distance += offset
                offset = 0
                distance += len(PATTERN)
                tally[location] = tally[location] -1
            offset -= 1
            index = PATTERN.index(location)
            index -= 1
            index %= len(PATTERN)
            location = PATTERN[index]

        return distance
    
def main(filename: str) -> None:
    today: TodaysSolution = TodaysSolution()
    today.solve(filename, part)

if __name__ == '__main__':
    print(__file__)
    main(__file__)