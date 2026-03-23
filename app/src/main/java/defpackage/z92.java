package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.Publisher;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class z92 extends bt0 {
    private static final a e = new a(null);
    private om a;
    private List b;
    private String c;
    private long d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public z92(om omVar) {
        v11.e(omVar, "backend");
        this.a = omVar;
        this.b = new ArrayList();
        this.c = "";
    }

    @Override // defpackage.bt0
    protected Class c() {
        return y92.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.bt0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void d(y92 y92Var) {
        v11.e(y92Var, "command");
        ArrayList arrayList = new ArrayList();
        if (this.a.nativeSearchChatsLocal(y92Var.a(), arrayList)) {
            Publisher.publish(1020, 29, y92Var.b(), arrayList);
        }
        if (SystemClock.elapsedRealtime() < this.d + 60000 && TextUtils.equals(this.c, y92Var.a())) {
            Publisher.publish(1020, 22, y92Var.b(), this.b);
        } else if (this.a.nativeSearchChannels(y92Var.a(), arrayList)) {
            this.c = y92Var.a();
            this.d = SystemClock.elapsedRealtime();
            this.b = arrayList;
            Publisher.publish(1020, 22, y92Var.b(), arrayList);
        }
    }
}
