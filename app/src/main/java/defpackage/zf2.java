package defpackage;

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class zf2 extends oe0 {
    private Context b;
    private Uri c;

    zf2(oe0 oe0Var, Context context, Uri uri) {
        super(oe0Var);
        this.b = context;
        this.c = uri;
    }

    @Override // defpackage.oe0
    public String b() {
        return pe0.b(this.b, this.c);
    }

    @Override // defpackage.oe0
    public String c() {
        return pe0.d(this.b, this.c);
    }
}
