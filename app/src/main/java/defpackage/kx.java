package defpackage;

import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class kx implements jx {
    private final e2 a;
    private final cx b;
    private int c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements af2 {
        final /* synthetic */ e21 a;

        a(e21 e21Var) {
            this.a = e21Var;
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            e21 e21Var = this.a;
            if (e21Var != null) {
                e21Var.a(new ArrayList());
            }
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            kx.this.c += list.size();
            e21 e21Var = this.a;
            if (e21Var != null) {
                e21Var.a(list);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements af2 {
        final /* synthetic */ e21 a;

        b(e21 e21Var) {
            this.a = e21Var;
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            e21 e21Var = this.a;
            if (e21Var != null) {
                e21Var.a(new ArrayList());
            }
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            kx.this.c += list.size();
            e21 e21Var = this.a;
            if (e21Var != null) {
                e21Var.a(list);
            }
        }
    }

    public kx(e2 e2Var, cx cxVar) {
        this.a = e2Var;
        this.b = cxVar;
    }

    @Override // defpackage.jx
    public nv0 a(long j) {
        return this.b.a(j);
    }

    @Override // defpackage.jx
    public void b(long j, long j2, e21 e21Var) {
        this.a.J0(j, j2, new b(e21Var));
    }

    @Override // defpackage.jx
    public void c(long j, long j2, int i, e21 e21Var) {
        this.a.G0(j, j2, i, new a(e21Var));
    }

    @Override // defpackage.jx
    public List d(long j, int i) {
        List l0 = this.a.l0(j, i);
        this.c += l0.size();
        return l0;
    }

    @Override // defpackage.jx
    public List e(long j) {
        return this.a.l0(j, Math.max(this.c, 30));
    }
}
