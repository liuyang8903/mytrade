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
import okio.FileSystem;
import okio.Path;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@hc0(c = "okio.internal.-FileSystem$commonDeleteRecursively$sequence$1", f = "FileSystem.kt", l = {75}, m = "invokeSuspend")
/* renamed from: okio.internal.-FileSystem$commonDeleteRecursively$sequence$1, reason: invalid class name */
/* loaded from: classes2.dex */
final class FileSystem$commonDeleteRecursively$sequence$1 extends ve2 implements bw0 {
    final /* synthetic */ Path $fileOrDirectory;
    final /* synthetic */ FileSystem $this_commonDeleteRecursively;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileSystem$commonDeleteRecursively$sequence$1(FileSystem fileSystem, Path path, s80 s80Var) {
        super(2, s80Var);
        this.$this_commonDeleteRecursively = fileSystem;
        this.$fileOrDirectory = path;
    }

    @Override // defpackage.hc
    public final s80 create(Object obj, s80 s80Var) {
        FileSystem$commonDeleteRecursively$sequence$1 fileSystem$commonDeleteRecursively$sequence$1 = new FileSystem$commonDeleteRecursively$sequence$1(this.$this_commonDeleteRecursively, this.$fileOrDirectory, s80Var);
        fileSystem$commonDeleteRecursively$sequence$1.L$0 = obj;
        return fileSystem$commonDeleteRecursively$sequence$1;
    }

    @Override // defpackage.bw0
    public final Object invoke(wm2 wm2Var, s80 s80Var) {
        return ((FileSystem$commonDeleteRecursively$sequence$1) create(wm2Var, s80Var)).invokeSuspend(b83.a);
    }

    @Override // defpackage.hc
    public final Object invokeSuspend(Object obj) {
        Object e = l61.e();
        int i = this.label;
        if (i == 0) {
            bf2.b(obj);
            wm2 wm2Var = (wm2) this.L$0;
            FileSystem fileSystem = this.$this_commonDeleteRecursively;
            v7 v7Var = new v7();
            Path path = this.$fileOrDirectory;
            this.label = 1;
            if (FileSystem.collectRecursively(wm2Var, fileSystem, v7Var, path, false, true, this) == e) {
                return e;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
        }
        return b83.a;
    }
}
