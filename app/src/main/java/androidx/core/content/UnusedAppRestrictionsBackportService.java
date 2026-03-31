package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.c21;
import defpackage.d21;
import defpackage.q83;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {
    private d21.a m = new a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends d21.a {
        a() {
        }

        @Override // defpackage.d21
        public void s(c21 c21Var) {
            if (c21Var == null) {
                return;
            }
            UnusedAppRestrictionsBackportService.this.a(new q83(c21Var));
        }
    }

    protected abstract void a(q83 q83Var);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.m;
    }
}
