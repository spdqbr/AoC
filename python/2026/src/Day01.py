from Solution import Solution
from functools import reduce
import operator

part : int = 4

class TodaysSolution(Solution):
    def part_1(self, data: list[str]) -> None:
        map = {}
        for line in data:
            if not line in map:
                map[line] = 0
            map[line] = map[line]+1

        sorted_dict = dict(sorted(map.items(), key=lambda item: item[1]))
        sorted_keys = [ int(key) for key in sorted_dict]

        m = reduce(operator.mul, sorted_keys[-3:])
        print(m)

    def part_2(self, data: list[str]) -> None:
        map = {}
        for line in data:
            if not line in map:
                map[line] = 0
            map[line] = map[line]+1

        sorted_dict = dict(sorted(map.items(), key=lambda item: item[1]))
        sorted_keys = [ int(key) for key in sorted_dict]

        m = reduce(operator.mul, sorted_keys[0:3])
        print(m)
    
def main(filename: str) -> None:
    today: TodaysSolution = TodaysSolution()
    today.solve(filename, part)

if __name__ == '__main__':
    print(__file__)
    main(__file__)