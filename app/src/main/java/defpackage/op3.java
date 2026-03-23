package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class op3 implements Comparator {
    op3() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        bq3 bq3Var = (bq3) obj;
        bq3 bq3Var2 = (bq3) obj2;
        np3 np3Var = new np3(bq3Var);
        np3 np3Var2 = new np3(bq3Var2);
        while (np3Var.hasNext() && np3Var2.hasNext()) {
            int compareTo = Integer.valueOf(np3Var.a() & 255).compareTo(Integer.valueOf(np3Var2.a() & 255));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return Integer.valueOf(bq3Var.h()).compareTo(Integer.valueOf(bq3Var2.h()));
    }
}
