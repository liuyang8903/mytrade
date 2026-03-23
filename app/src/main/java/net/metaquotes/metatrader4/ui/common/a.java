package net.metaquotes.metatrader4.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.mx2;
import defpackage.uh0;
import defpackage.xs0;
import defpackage.xu2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a extends FrameLayout implements xs0 {
    private mx2 m;
    private boolean n;

    a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            return;
        }
        c();
    }

    public final mx2 a() {
        if (this.m == null) {
            this.m = b();
        }
        return this.m;
    }

    protected mx2 b() {
        return new mx2(this, false);
    }

    protected void c() {
        if (this.n) {
            return;
        }
        this.n = true;
        ((uh0) e()).a((EmptyDataStub) xu2.a(this));
    }

    @Override // defpackage.ws0
    public final Object e() {
        return a().e();
    }
}
