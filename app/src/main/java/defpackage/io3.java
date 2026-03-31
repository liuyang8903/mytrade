package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.b;
import defpackage.v5;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class io3 {
    private final SparseIntArray a = new SparseIntArray();
    private b b;

    public io3(b bVar) {
        x42.l(bVar);
        this.b = bVar;
    }

    public final int a(Context context, int i) {
        return this.a.get(i, -1);
    }

    public final int b(Context context, v5.f fVar) {
        x42.l(context);
        x42.l(fVar);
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
