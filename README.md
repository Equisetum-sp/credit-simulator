# Credit Simulator

### A simple CLI application to mock credit calculation 
This program use Mocki.io fake API service to mock sample JSON data. Current URL: https://mocki.io/v1/e67126ab-5e04-4d62-98be-1a48f12e6b7f

## Requirement
* Java Runtime Environment 19

## How to run sample jar

- ### Using local desktop
  Clone this repository to your local
  In the root directory, use following command
    ```shell
    cd docker
    java -jar credit_simulator.jar
    ```
    Optionally, you can also run the program with an input file.
    ```shell
    cd docker
    java -jar credit_simulator.jar file_inputs.txt
    ```
- ### Using docker
    A docker image for this program is available at https://hub.docker.com/r/equisetumsp/credit_simulator.
    Simply pull the image and run with an interactive shell.
    ```shell
    docker pull equisetumsp/credit_simulator:latest
    docker run -it equisetumsp/credit_simulator:latest sh
    ```
    After running the container, simply run the jar file through shell command (note: file_inputs.txt is automatically included in the image)
    ```shell
    java -jar credit_simulator.jar file_inputs.txt
    ```
  
## Using the application
Upon running the application, the application will automatically read input from file if provided.
After all input is processed or if there are no files provided, the program will show 3 commands and wait for user input.\
\
Below are description for every available commands (can be shown by entering command `show`). All of the following commands can be input manually or using text file. When using a file for input, it is mandatory to write each command in a different line.

#### System Commands
`show`&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;Show all available commands\
`exit`&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;Exit and end program

#### Data Processing Commands
`load`&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;Load existing data from mocki.io. Upon success, automatically execute 'calculate' command\
`calculate`&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;Show current loan data and calculation result

#### Manual Data Input Commands
`jenis <'mobil' | 'motor'>`&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;Set or modify vehicle type\
`kondisi <'baru' | 'bekas'>`&emsp;&emsp;&emsp;&emsp;Set or modify vehicle status\
`tahun <year>`&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;Set or modify vehicle year (require 'kondisi' to be set first)\
`nominal <loan_amount>`&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;Set or modify loan amount. Must not exceed 1000000000\
`tenor <tenor>`&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;Set or modify loan tenor, Must be between 1-6 years\
`dp <dp_amount>`&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;Set or modify loan dp

- ### Manual data input
  It is possible to input loan data without order. However some fields (such as `tahun`, `dp`) rely on the value from other other fields. Therefore it is recommended to use the following order when inputting data using commands:
  1. `jenis`
  2. `kondisi`
  3. `tahun`
  4. `nominal`
  5. `tenor`
  6. `dp`
  7. `calculate` (data input from command doesn't automatically trigger `calculate` command)