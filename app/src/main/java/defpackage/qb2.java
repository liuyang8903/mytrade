package defpackage;

import android.text.TextUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.util.Set;
import net.metaquotes.channels.g;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class qb2 extends bt0 {
    private final sw0 a;
    private final zh b;
    private final xg1 c;
    private final n31 d;
    private final Set e;

    public qb2(sw0 sw0Var, zh zhVar, xg1 xg1Var, n31 n31Var, Set set) {
        this.a = sw0Var;
        this.b = zhVar;
        this.c = xg1Var;
        this.d = n31Var;
        this.e = set;
    }

    private g e() {
        g gVar = new g();
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((o9) it.next()).a(gVar);
        }
        return gVar;
    }

    private void g(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.c.get())) {
            return;
        }
        String c = e().c(str);
        HttpURLConnection c2 = this.a.c("https://" + str2 + "/api/users/status", c);
        if (c2 == null) {
            return;
        }
        try {
            c2.getResponseCode();
        } finally {
            c2.disconnect();
        }
    }

    @Override // defpackage.bt0
    protected Class c() {
        return pb2.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.bt0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(pb2 pb2Var) {
        try {
            g(pb2Var.a(), this.b.a());
        } catch (IOException unused) {
            this.d.a("Chat", "unable to send MqID");
        }
    }
}
