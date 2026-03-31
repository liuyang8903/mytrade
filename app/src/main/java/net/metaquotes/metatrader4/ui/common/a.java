package net.metaquotes.metatrader4.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.db3;
import defpackage.hk0;
import defpackage.l83;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a extends FrameLayout implements zw0 {
    private db3 m;
    private boolean n;

    a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            return;
        }
        c();
    }

    public final db3 a() {
        if (this.m == null) {
            this.m = b();
        }
        return this.m;
    }

    protected db3 b() {
        return new db3(this, false);
    }

    protected void c() {
        if (this.n) {
            return;
        }
        this.n = true;
        ((hk0) e()).a((EmptyDataStub) l83.a(this));
    }

    @Override // defpackage.yw0
    public final Object e() {
        return a().e();
    }
}
