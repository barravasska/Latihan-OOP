class Mahasiswa(
    val nama: String,
    val nim: String,
    val jurusan: String,
    val nilai_tugas: Double,
    val nilai_ujian: Double,)
{
    init {
        validasi()
        perkenalan()
        tampikandata()
        hitungNilaiAkhir()
    }
    //Lakukan fungsi validasi NIM, jika kurang dari 6 karakter maka muncul keterangan
    //NIM tidak valid
    //Dijalankan otomatis
    fun perkenalan(){
        println("Perkenalkan saya mahasiswa dengan $nama $nim $jurusan")
    }

    private fun validasi(){
        if ( nim.length < 6 ){
            println("Nim tidak Valid")
        }else
            println("$nim Valid")
    }

    fun hitungNilaiAkhir(): Double {
        val nilai_akhir = (nilai_tugas * 0.4)+(nilai_ujian * 0.6)
        return nilai_akhir
    }

    private fun tampikandata(){
        println("Nilai anda $nama adalah ${hitungNilaiAkhir()} dan anda masuk ke grade ${tampilkanGrade()}")
    }

    fun tampilkanGrade(): Char {
        val nilai_akhir = hitungNilaiAkhir()
        return when {
            nilai_akhir >= 85 -> 'A'
            nilai_akhir >= 75 -> 'B'
            nilai_akhir >= 55 -> 'C'
            nilai_akhir >= 40 -> 'D'
            else -> 'E'
        }
    }

    fun infoMahasiswa() {
        println("Nama $nama | Nim $nim | Jurusan $jurusan")
        println("Nilai Akhir ${hitungNilaiAkhir()} | Grade ${tampilkanGrade()}")
        println("Mahasiswa ini ${menghitungKelulusan()}")
        println("===============================================================")
    }

    fun menghitungKelulusan(): String {
        val nilai_akhir = hitungNilaiAkhir()
        return when {
            nilai_akhir < 60 -> "Tidak Lulus"
            else -> "Lulus"
        }
    }


}

fun main() {
    val mhs1 = Mahasiswa(nama = "Barra", nim = "22443032", jurusan = "AE", nilai_tugas =50.0, nilai_ujian = 30.0)
    mhs1.infoMahasiswa()
    val mhs2 = Mahasiswa(nama = "Sakha", nim = "2404083", jurusan = "AE", nilai_tugas = 70.0, nilai_ujian = 98.0)
    mhs2.infoMahasiswa()
}