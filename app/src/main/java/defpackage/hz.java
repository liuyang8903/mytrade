package defpackage;

import defpackage.qi0;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class hz implements dz {
    private final d2 a;
    private final az b;
    private final dp2 c;

    public hz(d2 d2Var, az azVar, dp2 dp2Var) {
        this.a = d2Var;
        this.b = azVar;
        this.c = dp2Var;
    }

    public static /* synthetic */ void f(sx0 sx0Var, List list) {
        if (sx0Var != null) {
            sx0Var.a(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(sx0 sx0Var) {
        if (sx0Var != null) {
            sx0Var.a(c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(long j, final sx0 sx0Var) {
        ArrayList arrayList = new ArrayList();
        int P = this.a.P(j);
        if (P == 0) {
            ob1.a().c(new Runnable() { // from class: fz
                @Override // java.lang.Runnable
                public final void run() {
                    hz.this.i(sx0Var);
                }
            });
            return;
        }
        for (int i = 0; i < P; i++) {
            int[] iArr = new int[1];
            ChatUser O = this.a.O(j, i, iArr);
            if (O != null) {
                qi0 qi0Var = new qi0(O);
                qi0Var.e(iArr);
                arrayList.add(qi0Var);
            }
        }
        final List c = this.b.c(arrayList);
        ob1.a().c(new Runnable() { // from class: gz
            @Override // java.lang.Runnable
            public final void run() {
                hz.f(sx0.this, c);
            }
        });
    }

    @Override // defpackage.dz
    public List a(List list, qi0.a aVar) {
        return this.b.a(list, aVar);
    }

    @Override // defpackage.dz
    public void b(List list, qi0.a aVar) {
        this.b.b(list, aVar);
    }

    @Override // defpackage.dz
    public List c() {
        return this.b.d();
    }

    @Override // defpackage.dz
    public void d(String str, f52 f52Var) {
        this.a.r(new aa2(str, f52Var));
    }

    @Override // defpackage.dz
    public void e(final long j, final sx0 sx0Var) {
        this.c.execute(new Runnable() { // from class: ez
            @Override // java.lang.Runnable
            public final void run() {
                hz.this.j(j, sx0Var);
            }
        });
    }
}
