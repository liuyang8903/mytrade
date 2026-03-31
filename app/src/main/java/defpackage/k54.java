package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class k54 implements p84 {
    protected int zzb = 0;

    protected static void j(Iterable iterable, List list) {
        l74.e(iterable);
        if (iterable instanceof q74) {
            List e = ((q74) iterable).e();
            q74 q74Var = (q74) list;
            int size = list.size();
            for (Object obj : e) {
                if (obj == null) {
                    String str = "Element at index " + (q74Var.size() - size) + " is null.";
                    int size2 = q74Var.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            throw new NullPointerException(str);
                        }
                        q74Var.remove(size2);
                    }
                } else if (obj instanceof e64) {
                    q74Var.U((e64) obj);
                } else {
                    q74Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof w84) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size3 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size3) {
                        throw new NullPointerException(str2);
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj2);
            }
        }
    }

    abstract int i();

    abstract void k(int i);

    public final byte[] m() {
        try {
            byte[] bArr = new byte[h()];
            m64 c = m64.c(bArr);
            f(c);
            c.d();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }
}
