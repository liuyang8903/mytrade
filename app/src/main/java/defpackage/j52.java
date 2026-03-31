package defpackage;

import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j52 {
    public static final j52 a = new j52();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements lv0 {
        final /* synthetic */ lv0 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(lv0 lv0Var) {
            super(0);
            this.m = lv0Var;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            File file = (File) this.m.invoke();
            if (k61.a(kp0.a(file), "preferences_pb")) {
                File absoluteFile = file.getAbsoluteFile();
                k61.d(absoluteFile, "file.absoluteFile");
                return absoluteFile;
            }
            throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    private j52() {
    }

    public final tb0 a(ae2 ae2Var, List list, w90 w90Var, lv0 lv0Var) {
        k61.e(list, "migrations");
        k61.e(w90Var, "scope");
        k61.e(lv0Var, "produceFile");
        return new h52(b(new ep0(q52.a, null, new a(lv0Var), 2, null), ae2Var, list, w90Var));
    }

    public final tb0 b(fu2 fu2Var, ae2 ae2Var, List list, w90 w90Var) {
        k61.e(fu2Var, "storage");
        k61.e(list, "migrations");
        k61.e(w90Var, "scope");
        return new h52(ub0.a.a(fu2Var, ae2Var, list, w90Var));
    }
}
