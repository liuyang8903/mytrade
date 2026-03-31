package defpackage;

import defpackage.dl0;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class zz implements vz {
    private final e2 a;
    private final sz b;
    private final m13 c;

    public zz(e2 e2Var, sz szVar, m13 m13Var) {
        this.a = e2Var;
        this.b = szVar;
        this.c = m13Var;
    }

    public static /* synthetic */ void f(e21 e21Var, List list) {
        if (e21Var != null) {
            e21Var.a(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(e21 e21Var) {
        if (e21Var != null) {
            e21Var.a(c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(long j, final e21 e21Var) {
        ArrayList arrayList = new ArrayList();
        int P = this.a.P(j);
        if (P == 0) {
            qg1.a().c(new Runnable() { // from class: wz
                @Override // java.lang.Runnable
                public final void run() {
                    zz.this.i(e21Var);
                }
            });
            return;
        }
        for (int i = 0; i < P; i++) {
            int[] iArr = new int[1];
            ChatUser O = this.a.O(j, i, iArr);
            if (O != null) {
                dl0 dl0Var = new dl0(O);
                dl0Var.e(iArr);
                arrayList.add(dl0Var);
            }
        }
        final List c = this.b.c(arrayList);
        qg1.a().c(new Runnable() { // from class: xz
            @Override // java.lang.Runnable
            public final void run() {
                zz.f(e21.this, c);
            }
        });
    }

    @Override // defpackage.vz
    public List a(List list, dl0.a aVar) {
        return this.b.a(list, aVar);
    }

    @Override // defpackage.vz
    public void b(List list, dl0.a aVar) {
        this.b.b(list, aVar);
    }

    @Override // defpackage.vz
    public List c() {
        return this.b.d();
    }

    @Override // defpackage.vz
    public void d(String str, af2 af2Var) {
        this.a.r(new wk2(str, af2Var));
    }

    @Override // defpackage.vz
    public void e(final long j, final e21 e21Var) {
        this.c.execute(new Runnable() { // from class: yz
            @Override // java.lang.Runnable
            public final void run() {
                zz.this.j(j, e21Var);
            }
        });
    }
}
