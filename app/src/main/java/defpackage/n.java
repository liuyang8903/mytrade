package defpackage;

import defpackage.dk1;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class n implements dk1 {
    protected int memoizedHashCode = 0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a implements dk1.a {
        protected static void h(Iterable iterable, List list) {
            j61.a(iterable);
            i(iterable, list);
        }

        private static void i(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        protected static v73 k(dk1 dk1Var) {
            return new v73(dk1Var);
        }
    }

    protected static void b(Iterable iterable, List list) {
        a.h(iterable, list);
    }

    abstract int c(ck2 ck2Var);

    v73 e() {
        return new v73(this);
    }

    public void h(OutputStream outputStream) {
        w10 Y = w10.Y(outputStream, w10.C(d()));
        f(Y);
        Y.V();
    }
}
