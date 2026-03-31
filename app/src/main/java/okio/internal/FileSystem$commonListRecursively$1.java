package okio.internal;

import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.hc0;
import defpackage.l61;
import defpackage.s80;
import defpackage.v7;
import defpackage.ve2;
import defpackage.wm2;
import java.util.Iterator;
import okio.FileSystem;
import okio.Path;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@hc0(c = "okio.internal.-FileSystem$commonListRecursively$1", f = "FileSystem.kt", l = {96}, m = "invokeSuspend")
/* renamed from: okio.internal.-FileSystem$commonListRecursively$1, reason: invalid class name */
/* loaded from: classes2.dex */
final class FileSystem$commonListRecursively$1 extends ve2 implements bw0 {
    final /* synthetic */ Path $dir;
    final /* synthetic */ boolean $followSymlinks;
    final /* synthetic */ FileSystem $this_commonListRecursively;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileSystem$commonListRecursively$1(Path path, FileSystem fileSystem, boolean z, s80 s80Var) {
        super(2, s80Var);
        this.$dir = path;
        this.$this_commonListRecursively = fileSystem;
        this.$followSymlinks = z;
    }

    @Override // defpackage.hc
    public final s80 create(Object obj, s80 s80Var) {
        FileSystem$commonListRecursively$1 fileSystem$commonListRecursively$1 = new FileSystem$commonListRecursively$1(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, s80Var);
        fileSystem$commonListRecursively$1.L$0 = obj;
        return fileSystem$commonListRecursively$1;
    }

    @Override // defpackage.bw0
    public final Object invoke(wm2 wm2Var, s80 s80Var) {
        return ((FileSystem$commonListRecursively$1) create(wm2Var, s80Var)).invokeSuspend(b83.a);
    }

    @Override // defpackage.hc
    public final Object invokeSuspend(Object obj) {
        wm2 wm2Var;
        v7 v7Var;
        Iterator<Path> it;
        Object e = l61.e();
        int i = this.label;
        if (i == 0) {
            bf2.b(obj);
            wm2 wm2Var2 = (wm2) this.L$0;
            v7 v7Var2 = new v7();
            v7Var2.addLast(this.$dir);
            wm2Var = wm2Var2;
            v7Var = v7Var2;
            it = this.$this_commonListRecursively.list(this.$dir).iterator();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$2;
            v7 v7Var3 = (v7) this.L$1;
            wm2Var = (wm2) this.L$0;
            bf2.b(obj);
            v7Var = v7Var3;
        }
        while (it.hasNext()) {
            Path next = it.next();
            FileSystem fileSystem = this.$this_commonListRecursively;
            boolean z = this.$followSymlinks;
            this.L$0 = wm2Var;
            this.L$1 = v7Var;
            this.L$2 = it;
            this.label = 1;
            if (FileSystem.collectRecursively(wm2Var, fileSystem, v7Var, next, z, false, this) == e) {
                return e;
            }
        }
        return b83.a;
    }
}
