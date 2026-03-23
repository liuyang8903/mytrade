package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.bv2;
import defpackage.qx0;
import defpackage.rx0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {
    private rx0.a m = new a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends rx0.a {
        a() {
        }

        @Override // defpackage.rx0
        public void s(qx0 qx0Var) {
            if (qx0Var == null) {
                return;
            }
            UnusedAppRestrictionsBackportService.this.a(new bv2(qx0Var));
        }
    }

    protected abstract void a(bv2 bv2Var);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.m;
    }
}
