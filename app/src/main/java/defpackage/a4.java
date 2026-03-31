package defpackage;

import android.text.Editable;
import defpackage.u03;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a4 implements u03.b {
    final a a;
    final int b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        void b(int i, Editable editable);
    }

    public a4(a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    @Override // u03.b
    public void afterTextChanged(Editable editable) {
        this.a.b(this.b, editable);
    }
}
