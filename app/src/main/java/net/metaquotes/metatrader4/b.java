package net.metaquotes.metatrader4;

import android.app.Application;
import defpackage.l40;
import defpackage.la1;
import defpackage.o7;
import defpackage.p7;
import defpackage.xs0;
import defpackage.xu2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class b extends Application implements xs0 {
    private boolean m = false;
    private final o7 n = new o7(new a());

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements l40 {
        a() {
        }

        @Override // defpackage.l40
        public Object get() {
            return net.metaquotes.metatrader4.a.a().a(new p7(b.this)).b();
        }
    }

    b() {
    }

    public final o7 a() {
        return this.n;
    }

    protected void b() {
        if (this.m) {
            return;
        }
        this.m = true;
        ((la1) e()).b((MT4Application) xu2.a(this));
    }

    @Override // defpackage.ws0
    public final Object e() {
        return a().e();
    }

    @Override // android.app.Application
    public void onCreate() {
        b();
        super.onCreate();
    }
}
