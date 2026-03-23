package defpackage;

import android.text.Editable;
import defpackage.qo2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class g4 implements qo2.b {
    final a a;
    final int b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void b(int i, Editable editable);
    }

    public g4(a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    @Override // qo2.b
    public void afterTextChanged(Editable editable) {
        this.a.b(this.b, editable);
    }
}
