package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.Publisher;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ft0 extends bt0 {
    private static final a d = new a(null);
    private om a;
    private List b;
    private long c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public ft0(om omVar) {
        v11.e(omVar, "backend");
        this.a = omVar;
        this.b = j10.h();
    }

    @Override // defpackage.bt0
    protected Class c() {
        return et0.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.bt0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void d(et0 et0Var) {
        v11.e(et0Var, "command");
        if (SystemClock.elapsedRealtime() < this.c + 60000) {
            Publisher.publish(1020, 19, et0Var.b(), this.b);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.a.nativeFriendsGet(et0Var.a(), arrayList)) {
            this.b = arrayList;
            this.c = SystemClock.elapsedRealtime();
            Publisher.publish(1020, 19, et0Var.b(), this.b);
        }
    }
}
