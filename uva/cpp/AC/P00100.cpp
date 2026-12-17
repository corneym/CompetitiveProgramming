/*
 * ThreeNPlusOne.cpp
 *
 *  Created on: 17 Sept 2024
 *      Author: mcorn
 */

#include <string>
#include <unordered_map>
#include <deque>
#include <iostream>
#include <cstdlib>
#include <cstdio>

using namespace std;

int main() {

	int start, end, tmp;
	while (scanf("%d %d", &start, &end) == 2) {
		cout << start << " " << end << " ";
		if (start > end) {
			tmp = start;
			start = end;
			end = tmp;
		}
		int max = 0;
		for (int i = start; i <= end; i++) {

			int N = i;
			int count = 1;
			while (N > 1) {
				if (N % 2 == 1) {
					N = 3 * N + 1;
				} else {
					N = N / 2;
				}
				count++;
			}
			if (count > max) {
				max = count;
			}
		}
		cout << max << endl;
	}

	return 0;
}


