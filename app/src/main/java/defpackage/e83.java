package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.b;
import defpackage.u5;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e83 {
    private final SparseIntArray a = new SparseIntArray();
    private b b;

    public e83(b bVar) {
        kw1.l(bVar);
        this.b = bVar;
    }

    public final int a(Context context, int i) {
        return this.a.get(i, -1);
    }

    public final int b(Context context, u5.f fVar) {
        kw1.l(context);
        kw1.l(fVar);
        int i = 0;
        if (!fVar.j()) {
            return 0;
        }
        int k = fVar.k();
        int a = a(context, k);
        if (a != -1) {
            return a;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= this.a.size()) {
                i = -1;
                break;
            }
            int keyAt = this.a.keyAt(i2);
            if (keyAt > k && this.a.get(keyAt) == 0) {
                break;
            }
            i2++;
        }
        if (i == -1) {
            i = this.b.h(context, k);
        }
        this.a.put(k, i);
        return i;
    }

    public final void c() {
        this.a.clear();
    }
}
