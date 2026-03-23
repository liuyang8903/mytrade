package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class hp3 implements ms3 {
    protected int zzb = 0;

    protected static void k(Iterable iterable, List list) {
        ir3.e(iterable);
        if (iterable instanceof nr3) {
            List e = ((nr3) iterable).e();
            nr3 nr3Var = (nr3) list;
            int size = list.size();
            for (Object obj : e) {
                if (obj == null) {
                    String str = "Element at index " + (nr3Var.size() - size) + " is null.";
                    int size2 = nr3Var.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            throw new NullPointerException(str);
                        }
                        nr3Var.remove(size2);
                    }
                } else if (obj instanceof bq3) {
                    nr3Var.N((bq3) obj);
                } else {
                    nr3Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof ts3) {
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

    abstract int j();

    abstract void l(int i);

    public final byte[] m() {
        try {
            byte[] bArr = new byte[h()];
            jq3 c = jq3.c(bArr);
            f(c);
            c.d();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }
}
