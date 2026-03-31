package defpackage;

import android.content.Context;
import androidx.work.b;
import defpackage.cz1;
import java.io.File;
import java.io.FilenameFilter;
import net.metaquotes.metatrader4.tools.SendCrashDumpWorker;
import net.metaquotes.metatrader4.tools.ZipFileWorker;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ga0 {
    public static /* synthetic */ boolean a(File file, String str) {
        return !str.endsWith(".zip");
    }

    public void b(Context context) {
        String[] list;
        StringBuilder f = eu2.f();
        if (f == null || (list = new File(f.toString()).list(new FilenameFilter() { // from class: fa0
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return ga0.a(file, str);
            }
        })) == null) {
            return;
        }
        ei3 e = ei3.e(context);
        for (String str : list) {
            e.a((cz1) ((cz1.a) new cz1.a(ZipFileWorker.class).l(new b.a().h("FILE_PATH", ((Object) f) + str).a())).a()).b((cz1) new cz1.a(SendCrashDumpWorker.class).a()).a();
        }
    }
}
