package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.Publisher;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vk2 extends fx0 {
    private static final a e = new a(null);
    private gn a;
    private List b;
    private String c;
    private long d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public vk2(gn gnVar) {
        k61.e(gnVar, "backend");
        this.a = gnVar;
        this.b = new ArrayList();
        this.c = "";
    }

    @Override // defpackage.fx0
    protected Class c() {
        return uk2.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.fx0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void d(uk2 uk2Var) {
        k61.e(uk2Var, "command");
        ArrayList arrayList = new ArrayList();
        if (this.a.nativeSearchChatsLocal(uk2Var.a(), arrayList)) {
            Publisher.publish(1020, 29, uk2Var.b(), arrayList);
        }
        if (SystemClock.elapsedRealtime() < this.d + 60000 && TextUtils.equals(this.c, uk2Var.a())) {
            Publisher.publish(1020, 22, uk2Var.b(), this.b);
        } else if (this.a.nativeSearchChannels(uk2Var.a(), arrayList)) {
            this.c = uk2Var.a();
            this.d = SystemClock.elapsedRealtime();
            this.b = arrayList;
            Publisher.publish(1020, 22, uk2Var.b(), arrayList);
        }
    }
}
