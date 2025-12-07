/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package favoritesequence;

public class FavoriteSequence {

    public FavoriteSequence() {
    }

    public int[] metodoCandido(int n, int[] secuencia) {
        int[] a = new int[n];
        int pos = 0;

        while (pos < n) {
            for (int i = 0; i < n; i++) {
                if (i == pos) {
                    if (i % 2 == 0) {
                        a[pos] = secuencia[i / 2];
                    }
                    if (i % 2 == 1) {
                        a[pos] = secuencia[n - 1 - (i / 2)];
                    }
                }
            }
            pos++;
        }

        return a;
    }

    public int[] metodoOptimo(int n, int[] secuencia) {
        int[] a = new int[n];
        int pos = 0, l = 0, r = n - 1;

        while (l <= r) {
            a[pos] = secuencia[l];
            if (pos + 1 < n) {
                a[pos + 1] = secuencia[r];
            }
            pos += 2;
            l++;
            r--;
        }
        return a;
    }

}
