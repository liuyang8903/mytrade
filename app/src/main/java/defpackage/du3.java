package defpackage;

import java.util.Arrays;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class du3 extends ut3 implements Set {
    private transient bu3 n;

    du3() {
    }

    static int i(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            if (max < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int highestOneBit = Integer.highestOneBit(max - 1);
        do {
            highestOneBit += highestOneBit;
        } while (highestOneBit * 0.7d < max);
        return highestOneBit;
    }

    public static du3 n(Object obj, Object obj2) {
        return p(2, obj, obj2);
    }

    private static du3 p(int i, Object... objArr) {
        if (i == 0) {
            return ju3.u;
        }
        if (i == 1) {
            Object obj = objArr[0];
            obj.getClass();
            return new ou3(obj);
        }
        int i2 = i(i);
        Object[] objArr2 = new Object[i2];
        int i3 = i2 - 1;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            Object obj2 = objArr[i6];
            if (obj2 == null) {
                throw new NullPointerException("at index " + i6);
            }
            int hashCode = obj2.hashCode();
            int a = qt3.a(hashCode);
            while (true) {
                int i7 = a & i3;
                Object obj3 = objArr2[i7];
                if (obj3 == null) {
                    objArr[i5] = obj2;
                    objArr2[i7] = obj2;
                    i4 += hashCode;
                    i5++;
                    break;
                }
                if (!obj3.equals(obj2)) {
                    a++;
                }
            }
        }
        Arrays.fill(objArr, i5, i, (Object) null);
        if (i5 == 1) {
            Object obj4 = objArr[0];
            obj4.getClass();
            return new ou3(obj4);
        }
        if (i(i5) < i2 / 2) {
            return p(i5, objArr);
        }
        if (i5 <= 0) {
            objArr = Arrays.copyOf(objArr, i5);
        }
        return new ju3(objArr, i4, objArr2, i3, i5);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof du3) && o() && ((du3) obj).o() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public abstract int hashCode();

    public final bu3 k() {
        bu3 bu3Var = this.n;
        if (bu3Var != null) {
            return bu3Var;
        }
        bu3 m = m();
        this.n = m;
        return m;
    }

    bu3 m() {
        Object[] array = toArray();
        int i = bu3.o;
        return bu3.k(array, array.length);
    }

    boolean o() {
        return false;
    }
}
