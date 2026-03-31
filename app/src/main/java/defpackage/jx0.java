package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.Publisher;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jx0 extends fx0 {
    private static final a d = new a(null);
    private gn a;
    private List b;
    private long c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public jx0(gn gnVar) {
        k61.e(gnVar, "backend");
        this.a = gnVar;
        this.b = j20.j();
    }

    @Override // defpackage.fx0
    protected Class c() {
        return ix0.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.fx0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void d(ix0 ix0Var) {
        k61.e(ix0Var, "command");
        if (SystemClock.elapsedRealtime() < this.c + 60000) {
            Publisher.publish(1020, 19, ix0Var.b(), this.b);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.a.nativeFriendsGet(ix0Var.a(), arrayList)) {
            this.b = arrayList;
            this.c = SystemClock.elapsedRealtime();
            Publisher.publish(1020, 19, ix0Var.b(), this.b);
        }
    }
}
