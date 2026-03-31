package defpackage;

import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class fe0 {
    private final mk1 a;
    private final o23 b;
    private final e2 c;
    private final yo2 d;
    private final ym1 e;

    public fe0(mk1 mk1Var, o23 o23Var, e2 e2Var, yo2 yo2Var, ym1 ym1Var) {
        this.a = mk1Var;
        this.b = o23Var;
        this.c = e2Var;
        this.d = yo2Var;
        this.e = ym1Var;
    }

    public void a() {
        this.a.b();
        this.b.a(null);
        this.d.putInt("GCM.Status", 4);
        this.e.a(null);
        this.c.L0();
        Publisher.publish(1009);
    }
}
