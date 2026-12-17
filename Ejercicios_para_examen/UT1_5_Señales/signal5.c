#include <stdio.h>
#include <unistd.h>
#include <time.h>
#include <signal.h>

int fd[2];

void funcion_señal1(int signum)
{
   int num;

   if(read(fd[0], &num, sizeof(num)) > 0) {
        if (num % 2 == 0) {
            printf("Número par %d recibido por el proceso P2 con pid %d \n", num, getpid());
        } else {
            printf("Número impar %d recibido por el proceso P3 con pid %d \n", num, getpid());
        }
    }
}



int main()
{
    signal(SIGUSR1, funcion_señal1);

    pid_t pid;
    
    pipe(fd);

    pid = fork();


    if (pid == 0) // p2
    {
        close(fd[1]);
        while(1) {
            pause();
        }

    } else {
        pid_t pid2;

        pid2 = fork();

        if (pid2 == 0) // p3
        {
            close(fd[1]);
            while(1) {
                pause();
            }
        } else { // p1
            close(fd[0]);
            int num;
            do{
                printf("Introduce número: ");
                scanf("%d", &num);
                
                write(fd[1], &num, sizeof(num));

                if (num %2 == 0) {
                    kill(pid, SIGUSR1);
                } else {
                    kill(pid2, SIGUSR1);
                }
                
            } while (num != 0);
            
            close(fd[1]);
            kill(pid, SIGKILL);
            printf("Mandando señal de terminación al proceso hijo P2 con pid %d \n", pid);
            kill(pid2, SIGKILL);
            printf("Mandando señal de terminación al proceso hijo P3 con pid %d \n", pid2);

            
            printf("Fin del proceso padre con pid %d \n", getpid());
        }
    }
    

}